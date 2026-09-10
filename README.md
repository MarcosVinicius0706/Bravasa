<!DOCTYPE html>
<html lang="pt-BR">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Cadastro Agrícola de Famílias</title>
  <style>
    * {
      box-sizing: border-box;
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
      margin: 0;
      padding: 0;
    }
    body {
      background-color: #f4f7f6;
      padding: 20px;
      color: #333;
    }
    .container {
      max-width: 800px;
      margin: 0 auto;
      background: #fff;
      padding: 25px;
      border-radius: 10px;
      box-shadow: 0 4px 10px rgba(0,0,0,0.1);
    }
    h2 {
      text-align: center;
      color: #2c3e50;
      margin-bottom: 20px;
    }
    .form-group {
      margin-bottom: 15px;
    }
    label {
      display: block;
      margin-bottom: 5px;
      font-weight: bold;
    }
    input {
      width: 100%;
      padding: 10px;
      border: 1px solid #ccc;
      border-radius: 5px;
      font-size: 14px;
    }
    button {
      width: 100%;
      padding: 12px;
      background-color: #27ae60;
      color: white;
      border: none;
      border-radius: 5px;
      font-size: 16px;
      font-weight: bold;
      cursor: pointer;
      transition: background 0.3s;
    }
    button:hover {
      background-color: #219150;
    }
    table {
      width: 100%;
      margin-top: 30px;
      border-collapse: collapse;
    }
    th, td {
      border: 1px solid #ddd;
      padding: 10px;
      text-align: left;
      font-size: 14px;
    }
    th {
      background-color: #2c3e50;
      color: white;
    }
    tr:nth-child(even) {
      background-color: #f9f9f9;
    }
  </style>
</head>
<body>

<div class="container">
  <h2>Cadastro Agrícola Familiar</h2>
  
  <form id="cadastroForm">
    <div class="form-group">
      <label for="nome">Nome do Responsável pela Família:</label>
      <input type="text" id="nome" required placeholder="Ex: João da Silva">
    </div>

    <div class="form-group">
      <label for="cpf">CPF do Responsável:</label>
      <input type="text" id="cpf" required placeholder="000.000.000-00">
    </div>

    <div class="form-group">
      <label for="telefone">Telefone / WhatsApp:</label>
      <input type="tel" id="telefone" required placeholder="(00) 90000-0000">
    </div>

    <div class="form-group">
      <label for="localidade">Local de Moradia / Comunidade / Sítio:</label>
      <input type="text" id="localidade" required placeholder="Ex: Sítio Boa Vista, Zona Rural">
    </div>

    <div class="form-group">
      <label for="cultura">Cultura que Planta (Cultivos):</label>
      <input type="text" id="cultura" required placeholder="Ex: Milho, Feijão, Mandioca">
    </div>

    <button type="submit">Cadastrar Família</button>
  </form>

  <h2>Famílias Cadastradas</h2>
  <table id="tabelaCadastro">
    <thead>
      <tr>
        <th>Responsável</th>
        <th>CPF</th>
        <th>Telefone</th>
        <th>Localidade</th>
        <th>Cultura</th>
      </tr>
    </thead>
    <tbody>
      <!-- Os dados cadastrados vão aparecer aqui -->
    </tbody>
  </table>
</div>

<script>
  document.getElementById('cadastroForm').addEventListener('submit', function(e) {
    e.preventDefault();

    // Captura dos valores
    const nome = document.getElementById('nome').value;
    const cpf = document.getElementById('cpf').value;
    const telefone = document.getElementById('telefone').value;
    const localidade = document.getElementById('localidade').value;
    const cultura = document.getElementById('cultura').value;

    // Adiciona na tabela
    const tabela = document.getElementById('tabelaCadastro').getElementsByTagName('tbody')[0];
    const novaLinha = tabela.insertRow();

    novaLinha.innerHTML = `
      <td>${nome}</td>
      <td>${cpf}</td>
      <td>${telefone}</td>
      <td>${localidade}</td>
      <td>${cultura}</td>
    `;

    // Limpa o formulário
    document.getElementById('cadastroForm').reset();
  });
</script>

</body>
</html>
