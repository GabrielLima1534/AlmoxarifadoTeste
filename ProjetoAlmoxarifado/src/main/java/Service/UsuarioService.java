package Service;

import Entities.Usuario;
import Repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository; //Importando o repositorio

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    } // construtor do usuario


    public Usuario buscarPorId(Long id){
        return usuarioRepository.findById(id).orElse(null);
    } //buscando o usuario por ID

    public Usuario Inserir(Usuario usuario){
        return usuarioRepository.save(usuario);
    } // salvar o usuario criado no repositorio

    //o usuario precisa ter apenas esses metodos, pois na minha cabeça isso faz sentido


}
