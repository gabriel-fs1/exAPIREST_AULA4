package br.ifsp.contacts.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactResponseDTO {
        
        private Long id;
        private String nome;
        private String email;
        private String telefone;
        private List<AddressResponseDTO> addresses;

        public Long getId() {
                return id;
        }

        public String getNome() {
                return nome;
        }

        public String getEmail() {
                return email;
        }

        public String getTelefone() {
                return telefone;
        }

        public List<AddressResponseDTO> getAddresses() {
                return addresses;
        }
        public void setId(Long id) {
                this.id = id;
        }
        public void setNome(String nome) {
                this.nome = nome;
        }
        public void setEmail(String email) {
                this.email = email;
        }
        public void setTelefone(String telefone) {
                this.telefone = telefone;
        }
}
