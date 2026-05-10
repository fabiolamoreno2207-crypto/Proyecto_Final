package edu.unam.practica_uno.auth.repository;


import edu.unam.practica_uno.auth.model.UserInfo;
import edu.unam.practica_uno.auth.model.UserInfoRole;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.annotation.Rollback;

import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
@Rollback(false)
class UserInfoRepositoryTest {
    private final TestEntityManager testEntityManager;
    private final UserInfoRepository userInfoRepository;

    @Autowired
    public UserInfoRepositoryTest(TestEntityManager testEntityManager, UserInfoRepository userInfoRepository) {
        this.testEntityManager = testEntityManager;
        this.userInfoRepository = userInfoRepository;
    }

    @Test
    public void testCreateUser() {
        // Crear rol persistido
        UserInfoRole role = new UserInfoRole();
        role.setUsrRoleName("USER");
        testEntityManager.persist(role);

        // Crear usuario con rol
        UserInfo user = new UserInfo();
        user.setUseName("Fabiola");
        user.setUseEmail("fabiola.moreno2207@gmail.com");
        user.setUsePasswd("moreno");
        user.setRole(role);

        UserInfo savedUser = userInfoRepository.save(user);
        UserInfo existUser = testEntityManager.find(UserInfo.class, savedUser.getUseId());

        assertThat(savedUser.getRole().getUsrRoleName()).isEqualTo("USER");
        assertThat(user.getUseEmail()).isEqualTo(existUser.getUseEmail());
    }

    @Test
    public void testCreateUser2() {
        // Crear rol persistido
        UserInfoRole role = new UserInfoRole();
        role.setUsrRoleName("ADMIN");
        testEntityManager.persist(role);

        // Crear usuario con rol
        UserInfo user = new UserInfo();
        user.setUseName("Fernanda");
        user.setUseEmail("fernanda@hotmail.com");
        user.setUsePasswd("contraseña");
        user.setRole(role);

        UserInfo savedUser = userInfoRepository.save(user);
        UserInfo existUser = testEntityManager.find(UserInfo.class, savedUser.getUseId());

        assertThat(savedUser.getRole().getUsrRoleName()).isEqualTo("ADMIN");
        assertThat(user.getUseEmail()).isEqualTo(existUser.getUseEmail());
    }

    @Test
    public void testUpdatePasswordAndRole() {
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(11, new SecureRandom());

        Optional<UserInfo> userInfo = userInfoRepository.findById(1L);
        if (userInfo.isPresent()) {
            UserInfo user = userInfo.get();

            // Buscar rol existente
            UserInfoRole role = testEntityManager.find(UserInfoRole.class, 1L);
            user.setRole(role);

            // Actualizar contraseña
            user.setUsePasswd(passwordEncoder.encode("user"));
            userInfoRepository.save(user);

            assertThat(passwordEncoder.matches("user", user.getUsePasswd())).isTrue();
        }
    }
}
