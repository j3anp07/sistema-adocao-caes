package adocao.strategy;

import adocao.exception.NegocioException;
import adocao.model.Adocao;
import adocao.model.Cao;
import adocao.model.Tutor;

public class RegraCondicaoSaudeGerenteStrategy implements RegraElegibilidadeAdocao {

    @Override
    public void validar(Cao cao, Tutor tutor, Adocao adocao) {
        String condicao = cao.getCondicaoSaude();
        if (condicao != null && !condicao.trim().isEmpty() && !"Saudável".equalsIgnoreCase(condicao.trim())) {
            if (adocao.getIdGerenteAutorizacao() == null || adocao.getIdGerenteAutorizacao() <= 0) {
                throw new NegocioException("Cão com condição de saúde especial (" + condicao + ") exige autorização de gerente.");
            }
        }
    }
}