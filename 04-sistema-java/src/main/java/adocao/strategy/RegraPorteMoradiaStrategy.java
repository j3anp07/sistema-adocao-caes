package adocao.strategy;

import adocao.exception.NegocioException;
import adocao.model.Adocao;
import adocao.model.Cao;
import adocao.model.Tutor;

public class RegraPorteMoradiaStrategy implements RegraElegibilidadeAdocao {

    @Override
    public void validar(Cao cao, Tutor tutor, Adocao adocao) {
        boolean caoGrande = "Grande".equalsIgnoreCase(cao.getPorte());
        boolean moraEmApartamento = "Apartamento".equalsIgnoreCase(tutor.getTipoMoradia());
        boolean semAutorizacaoGerente = (adocao.getIdGerenteAutorizacao() == null || adocao.getIdGerenteAutorizacao() <= 0);

        if (caoGrande && moraEmApartamento && semAutorizacaoGerente) {
            throw new NegocioException("Adoção de cão de porte Grande para morador de Apartamento exige autorização de um gerente.");
        }
    }
}