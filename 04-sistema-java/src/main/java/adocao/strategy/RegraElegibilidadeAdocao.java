package adocao.strategy;

import adocao.model.Adocao;
import adocao.model.Cao;
import adocao.model.Tutor;

public interface RegraElegibilidadeAdocao {
    void validar(Cao cao, Tutor tutor, Adocao adocao);
}