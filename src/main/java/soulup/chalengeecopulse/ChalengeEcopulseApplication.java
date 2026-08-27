package soulup.chalengeecopulse;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import soulup.chalengeecopulse.connection.DatabaseConnection;
import soulup.chalengeecopulse.dao.MissionDao;
import soulup.chalengeecopulse.dao.UserDao;
import soulup.chalengeecopulse.model.Mission;
import soulup.chalengeecopulse.model.User;
import soulup.chalengeecopulse.service.EcoPulseService;

@SpringBootApplication
public class ChalengeEcopulseApplication {

    public static void main(String[] args) {
        DatabaseConnection.initializeSchema();
        UserDao userDao = new UserDao();
        MissionDao missionDao = new MissionDao();
        EcoPulseService service = new EcoPulseService(userDao, missionDao);
        userDao.findAll().forEach(item -> userDao.deleteById(item.getId()));
        missionDao.findAll().forEach(item -> missionDao.deleteById(item.getId()));

        User user = service.cadastrarUsuario(new User("ext-001", "Ana Verde", "ana@ecopulse.com"));
        Mission mission = service.cadastrarMissao(new Mission("Mobilidade limpa", "Usar bicicleta ou transporte coletivo.",
                "Mobilidade", 5, 100));
        System.out.println("CREATE: usuário=" + user.getId() + ", missão=" + mission.getId());

        System.out.println("READ: usuários=" + userDao.findAll().size() + ", missões=" + missionDao.findAll().size());
        user.setUsername("Ana Verde Atualizada");
        userDao.update(user);
        System.out.println("UPDATE: " + userDao.findById(user.getId()).orElseThrow().getUsername());

        service.registrarAtividade(user.getId(), 2);
        User completed = service.concluirMissao(user.getId(), mission.getId());
        System.out.println("REGRA DE NEGÓCIO: pontos=" + completed.getPoints() + ", nível=" + service.calcularNivel(user.getId()));

        boolean deletedMission = missionDao.deleteById(mission.getId());
        boolean deletedUser = userDao.deleteById(user.getId());
        System.out.println("DELETE: missão=" + deletedMission + ", usuário=" + deletedUser);
    }
}
