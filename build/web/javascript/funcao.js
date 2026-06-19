/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

function buscarCEP() {
    let cep = document.getElementById("idcep").value;

    if (cep.length > 0) {
        // Remove caracteres não numéricos
        cep = cep.replace(/\D/g, '');

        fetch("https://viacep.com.br/ws/" + cep + "/json/")
                .then(response => {
                    if (!response.ok) {
                        throw new Error("Erro na requisição");
                    }
                    return response.json();
                })
                .then(data => {
                    // Verifica se o CEP existe
                    if (data.erro) {
                        alert("CEP não encontrado!");
                        document.getElementById("idrua").value = "";
                    } else
                    {

                        document.getElementById("idrua").value = data.logradouro;
                        document.getElementById("idbairro").value = data.bairro;
                        document.getElementById("idcidade").value = data.localidade;
                        document.getElementById("idnumero").focus();
                    }
                })
                .catch(error => {
                    alert("Erro: " + error.message);
                });
    }
}


function buscarCodigo() {
    let codigo = document.getElementById("idcodigo").value;

    if (codigo.length > 0) {
        fetch("Preencher", {
            method: "POST",
            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },
            body: "txtCodigo=" + codigo
        })
                // .then(response => response.text())
                .then(response => response.json())
                .then(data => {
                    if(data.erro){
                        alert(data.msg);
                    }
                    else
                    {
                    document.getElementById("idcodigo").value = data.codigo;
                    document.getElementById("idnome").value = data.nome;
                    document.getElementById("idlogin").value = data.login;
                    document.getElementById("senha").value = data.senha;
                    document.getElementById("idcidade").value = data.cidade;
                    document.getElementById("idbairro").value = data.bairro;
                    document.getElementById("idrua").value = data.rua;
                    document.getElementById("idnumero").value = data.numero;


                    }
                })
                .catch(error => {
                    alert("Erro:" + error);
                });
    }
}

function validarQtde(campo,estoque) {
    let aux = "";
    let aux1 = "";
    let qtde = 0
    let qestoque = 0
    try {
        aux = document.getElementById(campo).value;
        aux1 = document.getElementById(estoque).value;
        if (aux.trim().length > 0) {
            qtde = parseInt(aux);
            qestoque = parseInt(aux1);
            if ((qtde <= 0) || (qtde > qestoque)) {
                throw "A quantidade deve ser maior que zero e menor que e quantidade em estoque.";
            }
        }
        return true;
    } catch (erro) {
        alert("Erro: " + erro);
        return false;

    }
}
