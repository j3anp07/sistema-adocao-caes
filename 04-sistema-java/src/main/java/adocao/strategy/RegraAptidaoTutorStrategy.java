package adocao.strategy;

import adocao.exception.NegocioException;
import adocao.model.Adocao;
import adocao.model.Cao;
import adocao.model.Tutor;

public class RegraAptidaoTutorStrategy implements RegraElegibilidadeAdocao {

    @Override
    public void validar(Cao cao, Tutor tutor, Adocao adocao) {
        if (!"S".equalsIgnoreCase(tutor.getAtivo())) {
            throw new NegocioException("Este tutor está inativo no sistema.");
        }
        if (!"Apto".equalsIgnoreCase(tutor.getStatusAptidao())) {
            throw new NegocioException("O tutor não está apto para adoção (Status atual: " + tutor.getStatusAptidao() + ").");
        }
    }
}