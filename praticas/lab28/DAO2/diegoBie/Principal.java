public class Principal {

    public static void main(String[] args) {

        IPessoaDAO dao = new PessoaDAO();
        dao.conferir();

        // CREATE
        Pessoa p = new Pessoa(
                "Maria Silva",
                "maria@teste.com");

        dao.inserir(p);

        // READ
        Pessoa consulta =
                dao.consultarPorEmail("maria@teste.com");

        System.out.println(consulta);

        // UPDATE
        consulta.setNome("Maria Oliveira");

        dao.atualizar(consulta);

        // DELETE
        dao.excluir("maria@teste.com");
    }
}