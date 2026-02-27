package br.dev.borges.OSApiApplication.api.exceptionhandler;

import java.time.LocalDateTime;
import java.util.List;

public class ProblemaException 
{
    private Integer status;
    private LocalDateTime dataHora;
    private String titulo;

    private List<CampoProblema> listaCamposProblema;

    public List<CampoProblema> getCampos() {
        return listaCamposProblema;
    }

    public void setCampos(List<CampoProblema> listaCamposProblema) {
        this.listaCamposProblema = listaCamposProblema;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getStatus() {
        return status;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getTitulo() {
        return titulo;
    }
    
    public static class CampoProblema
    {
    private String nomeCampo;
    private String mensagemCampo;
    
        public CampoProblema(String nomeCampo, String mensagemCampo)
        {
            this.nomeCampo = nomeCampo;
            this.mensagemCampo = mensagemCampo;
        }

        public String getNomeCampo() {
            return nomeCampo;
        }

        public String getMensagemCampo() {
            return mensagemCampo;
        }

        public void setNomeCampo(String nomeCampo) {
            this.nomeCampo = nomeCampo;
        }

        public void setMensagemCampo(String mensagemCampo) {
            this.mensagemCampo = mensagemCampo;
        }
    
    }
}
