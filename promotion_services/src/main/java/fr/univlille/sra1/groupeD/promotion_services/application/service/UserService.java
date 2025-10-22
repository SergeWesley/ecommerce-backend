package fr.univlille.sra1.groupeD.promotion_services.application.service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.User;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
/**
 * Service pour la gestion des utilisateurs.
 * Permet de vérifier l'existence d'un utilisateur.
 */
public class UserService {

    @Autowired
    private UserRepository userRepository;

    /**
     * Vérifie si un utilisateur existe par son identifiant.
     * @param idUser identifiant de l'utilisateur
     * @return true si l'utilisateur existe, false sinon
     */
    public Boolean userExists(Long idUser) {
        Optional<User> user= this.userRepository.findById(idUser);
        return user.isPresent();
    }
}
