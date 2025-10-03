package br.com.empresa.rh.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@SuppressWarnings("serial")
@Entity
@Table(name = "tb_funcionario")
public class Funcionario implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "O nome do funcionário é obrigatório")
    @Column(nullable = false)
    private String nome;

    @NotBlank(message = "O email do funcionário é obrigatório")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "O telefone do funcionário é obrigatório")
    @Column(nullable = false)
    private String telefone;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "data_admissao", nullable = false)
    private Date dataAdmissao;

    @NotBlank(message = "O cargo do funcionário é obrigatório")
    @Column(nullable = false)
    private String cargo;

    @NotBlank(message = "O departamento do funcionário é obrigatório")
    @Column(nullable = false)
    private String departamento;

    // RELACIONAMENTOS
    @OneToOne(mappedBy = "funcionario", cascade = CascadeType.ALL)
    private DocumentoPessoal documentoPessoal;

    @OneToMany(mappedBy = "funcionario", cascade = CascadeType.ALL)
    private List<AvaliacaoDesempenho> avaliacoes;

    // Getters e Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Date getDataAdmissao() {
        return dataAdmissao;
    }
    public void setDataAdmissao(Date dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }

    public String getCargo() {
        return cargo;
    }
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getDepartamento() {
        return departamento;
    }
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public DocumentoPessoal getDocumentoPessoal() {
        return documentoPessoal;
    }
    public void setDocumentoPessoal(DocumentoPessoal documentoPessoal) {
        this.documentoPessoal = documentoPessoal;
    }

    public List<AvaliacaoDesempenho> getAvaliacoes() {
        return avaliacoes;
    }
    public void setAvaliacoes(List<AvaliacaoDesempenho> avaliacoes) {
        this.avaliacoes = avaliacoes;
    }
}