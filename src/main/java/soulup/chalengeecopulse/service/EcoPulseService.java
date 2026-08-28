package soulup.chalengeecopulse.service;

import soulup.chalengeecopulse.dao.MissionDao;
import soulup.chalengeecopulse.dao.UserDao;
import soulup.chalengeecopulse.model.Mission;
import soulup.chalengeecopulse.model.User;

import java.util.Optional;

public class EcoPulseService {
    private final UserDao userDao;
    private final MissionDao missionDao;

    public EcoPulseService(UserDao userDao, MissionDao missionDao) {
        this.userDao = userDao;
        this.missionDao = missionDao;
    }

    public User cadastrarUsuario(User user) {
        validarUsuario(user);
        if (userDao.findAll().stream().anyMatch(item -> item.getEmail().equalsIgnoreCase(user.getEmail()))) {
            throw new IllegalArgumentException("Já existe um usuário com este e-mail");
        }
        return userDao.create(user);
    }

    public Mission cadastrarMissao(Mission mission) {
        if (mission.getTitle() == null || mission.getTitle().isBlank())
            throw new IllegalArgumentException("O título da missão é obrigatório");
        if (mission.getTarget() <= 0 || mission.getPoints() <= 0)
            throw new IllegalArgumentException("Meta e pontuação devem ser maiores que zero");
        return missionDao.create(mission);
    }

    public User registrarAtividade(Long userId, int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("A quantidade da atividade deve ser positiva");
        User user = obterUsuario(userId);
        user.setPoints(user.getPoints() + quantidade * 10);
        user.setCurrentStreak(user.getCurrentStreak() + 1);
        return userDao.update(user);
    }

    public User concluirMissao(Long userId, Long missionId) {
        User user = obterUsuario(userId);
        Mission mission = missionDao.findById(missionId)
                .orElseThrow(() -> new IllegalArgumentException("Missão não encontrada"));
        if (!mission.isActive()) throw new IllegalStateException("A missão está inativa");
        user.setPoints(user.getPoints() + mission.getPoints());
        user.setCurrentStreak(user.getCurrentStreak() + 1);
        return userDao.update(user);
    }

    public String calcularNivel(Long userId) {
        int points = obterUsuario(userId).getPoints();
        if (points >= 1000) return "Guardião do planeta";
        if (points >= 500) return "Agente sustentável";
        if (points >= 200) return "Explorador verde";
        return "Iniciante consciente";
    }

    private User obterUsuario(Long userId) {
        return userDao.findById(userId).orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
    }

    private void validarUsuario(User user) {
        if (user == null || user.getUsername() == null || user.getUsername().isBlank())
            throw new IllegalArgumentException("O nome do usuário é obrigatório");
        if (user.getEmail() == null || !user.getEmail().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))
            throw new IllegalArgumentException("Informe um e-mail válido");
    }
}
