package Service;

import Entities.Operacao;
import Entities.Produtos;
import Repositories.OperacaoRepository;
import Repositories.ProdutosRepository;
import org.springframework.stereotype.Service;

@Service
public class OperacaoService {

    private OperacaoRepository operacaoRepository; // trazendo o repositorio das operações

    public OperacaoService(OperacaoRepository operacaoRepository){
        this.operacaoRepository = operacaoRepository;
    } // contrutor do repositorio

    public Operacao findById(Long operacao_id){
        return operacaoRepository.findById(operacao_id).orElseThrow(() ->
                new RuntimeException("Operação não descobrida"));
    }

    public Operacao salvar(Operacao operacao){
        return operacaoRepository.save(operacao);
    }

    public Operacao atualizar(Operacao operacao, Operacao novaOperacao){
        return operacaoRepository.save(operacao);
    }

    public void deletar(Operacao operacao){
        operacaoRepository.delete(operacao);
    }
}
