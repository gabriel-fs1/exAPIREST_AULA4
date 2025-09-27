package br.ifsp.contacts.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
            
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressResponseDTO {

        private Long id;
        private String rua;
        private String cidade;
        private String estado;
        private String cep;

        public Long getId() {
                return id;
        }
        
        public String getRua() {
                return rua;
        }

        public String getCidade() {
                return cidade;
        }

        public String getEstado() {
                return estado;
        }

        public String getCep() {
                return cep;
        }

        public void setId(Long id) {
                this.id = id;
        }
        public void setRua(String rua) {
                this.rua = rua;
        }
        public void setCidade(String cidade) {
                this.cidade = cidade;
        }
        public void setEstado(String estado) {
                this.estado = estado;
        }
        public void setCep(String cep) {
                this.cep = cep;
        }
}
