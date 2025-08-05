package dio.my_first_web_api.controller;

import dio.my_first_web_api.model.User;
import dio.my_first_web_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repository;

    @GetMapping()
    public List<User> getUsers(){
        return repository.findAll();
    }

    @GetMapping("/{username}")
    public User getOne(@PathVariable("username") String username){
        return repository.findByUsername(username);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable("id") Integer id){
        repository.deleteById(id);
        return "Usuário de id: " + id + " deletado com sucesso!";
    }

    @PostMapping()
    public String postUser(@RequestBody User user){
        repository.save(user);
        return "Usuário adicionado com sucesso!";
    }

    @PutMapping()
    public String putUser(@RequestBody User user){
        repository.save(user);
        return "Usuário atualizado com sucesso!";
    }
}
