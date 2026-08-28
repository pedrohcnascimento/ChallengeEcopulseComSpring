package soulup.chalengeecopulse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import soulup.chalengeecopulse.connection.DatabaseConnection;
import soulup.chalengeecopulse.dao.MissionDao;
import soulup.chalengeecopulse.dao.UserDao;
import soulup.chalengeecopulse.model.Mission;
import soulup.chalengeecopulse.model.User;
import soulup.chalengeecopulse.service.EcoPulseService;

import static org.junit.jupiter.api.Assertions.*;

class CrudAndBusinessRulesTest {
    private UserDao userDao;
    private MissionDao missionDao;
    private EcoPulseService service;

    @BeforeEach
    void setUp() {
        DatabaseConnection.initializeSchema();
        userDao = new UserDao();
        missionDao = new MissionDao();
        service = new EcoPulseService(userDao, missionDao);
        userDao.findAll().forEach(user -> userDao.deleteById(user.getId()));
        missionDao.findAll().forEach(mission -> missionDao.deleteById(mission.getId()));
    }

    @Test
    void deveExecutarCrudCompletoDeUsuario() {
        User created = service.cadastrarUsuario(new User("ext-test", "Usuário Teste", "teste@ecopulse.com"));
        assertNotNull(created.getId());
        assertTrue(userDao.findById(created.getId()).isPresent());

        created.setUsername("Usuário Editado");
        userDao.update(created);
        assertEquals("Usuário Editado", userDao.findById(created.getId()).orElseThrow().getUsername());

        assertTrue(userDao.deleteById(created.getId()));
        assertTrue(userDao.findById(created.getId()).isEmpty());
    }

    @Test
    void deveAplicarPontuacaoECalcularNivelAoConcluirMissao() {
        User user = service.cadastrarUsuario(new User("ext-rule", "Regra", "regra@ecopulse.com"));
        Mission mission = service.cadastrarMissao(new Mission("Reciclar", "Separar resíduos", "Reciclagem", 1, 100));

        service.registrarAtividade(user.getId(), 10);
        User result = service.concluirMissao(user.getId(), mission.getId());

        assertEquals(200, result.getPoints());
        assertEquals("Explorador verde", service.calcularNivel(user.getId()));
    }

    @Test
    void deveRejeitarEmailDuplicado() {
        service.cadastrarUsuario(new User("ext-a", "A", "duplicado@ecopulse.com"));
        assertThrows(IllegalArgumentException.class,
                () -> service.cadastrarUsuario(new User("ext-b", "B", "duplicado@ecopulse.com")));
    }
}
