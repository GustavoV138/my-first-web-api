package dio.my_first_web_api.repository;

import dio.my_first_web_api.handler.BusinessException;
import dio.my_first_web_api.model.User;
import java.util.*;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    public void save(User user){
        if(user.getLogin()==null)
            throw new BusinessException("O campo 'Login' é obrigatório!");
        if(user.getId() == null)
            System.out.println("SAVE - Recebendo o usuário na camada de repositório");
         else
            System.out.println("UPDATE - Recebendo o usuário na camada de repositório");
            System.out.println(user);
    }

    public void deleteById(Integer id){
        System.out.printf("DELETE/id - Recebendo o id: %d para excluir um usuário%n", id);
        System.out.println(id);
    }

    public List<User> findAll(){
        System.out.println("LIST - Listando os usuários do sistema");
        List<User> users = new ArrayList<>();
        users.add(new User("gustavov123", "senhaGustavo"));
        users.add(new User("joaov123", "senhaJoao"));
        return users;
    }

    public User findById(Integer id){
        System.out.printf("FIND/id - Recebendo o id: %d para localizar um usuário%n", id);
        return new User("gustavov123", "senhaGustavo");
    }

    public User findByUsername(String username){
        System.out.printf("FIND/username - Recebendo o usesrname: %s para localizar o usuário%n", username);
        return new User("joaov123", "senhaJoao");
    }


}
