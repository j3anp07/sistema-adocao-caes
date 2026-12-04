package adocao.service;

import adocao.dao.AnexoMedicoDAO;
import adocao.dao.CaoDAO;
import adocao.dao.ItemEssencialDAO;
import adocao.dao.RegistroMedicoDAO;
import adocao.exception.NegocioException;
import adocao.model.AnexoMedico;
import adocao.model.Cao;
import adocao.model.ItemEssencial;
import adocao.model.RegistroMedico;

import java.time.LocalDate;
import java.util.List;

public class RegistroMedicoService {

    private final RegistroMedicoDAO registroMedicoDAO;
    private final AnexoMedicoDAO anexoMedicoDAO;
    private final ItemEssencialDAO itemEssencialDAO;
    private final CaoDAO caoDAO;

    public RegistroMedicoService(RegistroMedicoDAO registroMedicoDAO,
                                 AnexoMedicoDAO anexoMedicoDAO,
                                 ItemEssencialDAO itemEssencialDAO,
                                 CaoDAO caoDAO) {
        this.registroMedicoDAO = registroMedicoDAO;
        this.anexoMedicoDAO = anexoMedicoDAO;
        this.itemEssencialDAO = itemEssencialDAO;
        this.caoDAO = caoDAO;
    }

    public RegistroMedico registrarAtendimento(RegistroMedico registro) {
        if (registro == null) {
            throw new NegocioException("Os dados do registro médico são obrigatórios.");
        }
        if (registro.getIdCao() <= 0 || registro.getIdFuncionario() <= 0) {
            throw new NegocioException("O cão e o funcionário responsável são obrigatórios.");
        }
        if (registro.getTipoAtendimento() == null || registro.getTipoAtendimento().trim().isEmpty()) {
            throw new NegocioException("O tipo de atendimento é obrigatório.");
        }

        Cao cao = caoDAO.buscarPorId(registro.getIdCao());
        if (cao == null) {
            throw new NegocioException("Cão não encontrado.");
        }

        if (registro.getDataAtendimento() == null) {
            registro.setDataAtendimento(LocalDate.now());
        }

        return registroMedicoDAO.salvar(registro);
    }

    public AnexoMedico adicionarAnexo(AnexoMedico anexo) {
        if (anexo == null || anexo.getIdRegistro() <= 0) {
            throw new NegocioException("O registro médico vinculado ao anexo é obrigatório.");
        }
        if (anexo.getNomeArquivo() == null || anexo.getNomeArquivo().trim().isEmpty()) {
            throw new NegocioException("O nome do arquivo é obrigatório.");
        }
        if (anexo.getCaminhoArquivo() == null || anexo.getCaminhoArquivo().trim().isEmpty()) {
            throw new NegocioException("O caminho do arquivo é obrigatório.");
        }

        RegistroMedico registro = registroMedicoDAO.buscarPorId(anexo.getIdRegistro());
        if (registro == null) {
            throw new NegocioException("Registro médico não encontrado.");
        }

        return anexoMedicoDAO.salvar(anexo);
    }

    public ItemEssencial cadastrarItemEssencial(ItemEssencial item) {
        if (item == null || item.getNome() == null || item.getNome().trim().isEmpty()) {
            throw new NegocioException("O nome do item essencial é obrigatório.");
        }
        if (item.getTipo() == null || item.getTipo().trim().isEmpty()) {
            throw new NegocioException("O tipo do item essencial é obrigatório.");
        }
        if (item.getAtivo() == null || item.getAtivo().trim().isEmpty()) {
            item.setAtivo("S");
        }
        return itemEssencialDAO.salvar(item);
    }

    public List<RegistroMedico> listarHistoricoPorCao(int idCao) {
        return registroMedicoDAO.listarPorCao(idCao);
    }

    public List<AnexoMedico> listarAnexosPorRegistro(int idRegistro) {
        return anexoMedicoDAO.listarPorRegistro(idRegistro);
    }

    public List<ItemEssencial> listarItensEssenciais() {
        return itemEssencialDAO.listarTodos();
    }
}