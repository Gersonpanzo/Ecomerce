public class Main{
    static void main(String[] args) {
        Item item1 = new Item(1, "Fanta Uva 1,5L", 11.49);
        Item item2 = new Item(2, "Coca-Cola 2L", 12.99);
        Item item3 = new Item(3, "Guaraná Antarctica 2L", 9.99);
        Item item4 = new Item(4, "Pepsi 2L", 10.49);
        Item item5 = new Item(5, "Água Mineral 1,5L", 3.50);
        Item item6 = new Item(6, "Suco de Laranja 1L", 8.99);
        Item item7 = new Item(7, "Leite Integral 1L", 5.49);
        Item item8 = new Item(8, "Café Pilão 500g", 18.90);
        Item item9 = new Item(9, "Açúcar Refinado 1kg", 4.99);
        Item item10 = new Item(10, "Arroz Branco 5kg", 24.90);

        Item item11 = new Item(11, "Feijão Carioca 1kg", 8.49);
        Item item12 = new Item(12, "Macarrão Espaguete 500g", 4.79);
        Item item13 = new Item(13, "Óleo de Soja 900ml", 7.99);
        Item item14 = new Item(14, "Farinha de Trigo 1kg", 5.29);
        Item item15 = new Item(15, "Sal Refinado 1kg", 2.99);
        Item item16 = new Item(16, "Biscoito Oreo 90g", 4.50);
        Item item17 = new Item(17, "Chocolate Lacta 90g", 6.99);
        Item item18 = new Item(18, "Batata Pringles 104g", 12.90);
        Item item19 = new Item(19, "Pão de Forma 500g", 8.49);
        Item item20 = new Item(20, "Margarina Qualy 500g", 9.99);

        Item item21 = new Item(21, "Queijo Mussarela 200g", 12.50);
        Item item22 = new Item(22, "Presunto 200g", 8.90);
        Item item23 = new Item(23, "Iogurte Natural 170g", 3.99);
        Item item24 = new Item(24, "Manteiga 200g", 11.90);
        Item item25 = new Item(25, "Ovos Brancos 12 unidades", 12.99);
        Item item26 = new Item(26, "Frango Congelado 1kg", 16.90);
        Item item27 = new Item(27, "Carne Moída 500g", 19.90);
        Item item28 = new Item(28, "Salsicha 500g", 9.49);
        Item item29 = new Item(29, "Atum em Lata 170g", 8.99);
        Item item30 = new Item(30, "Sardinha em Lata 125g", 5.49);

        Item item31 = new Item(31, "Detergente Ypê 500ml", 2.49);
        Item item32 = new Item(32, "Sabão em Pó 1kg", 12.90);
        Item item33 = new Item(33, "Amaciante 2L", 14.99);
        Item item34 = new Item(34, "Água Sanitária 1L", 4.29);
        Item item35 = new Item(35, "Desinfetante 2L", 7.99);
        Item item36 = new Item(36, "Esponja de Aço", 3.49);
        Item item37 = new Item(37, "Papel Higiênico 12 rolos", 18.90);
        Item item38 = new Item(38, "Creme Dental 90g", 5.99);
        Item item39 = new Item(39, "Sabonete Dove 90g", 4.99);
        Item item40 = new Item(40, "Shampoo Pantene 400ml", 19.90);

        Item item41 = new Item(41, "Condicionador Pantene 400ml", 20.90);
        Item item42 = new Item(42, "Desodorante Rexona 150ml", 13.90);
        Item item43 = new Item(43, "Escova de Dentes", 7.49);
        Item item44 = new Item(44, "Fio Dental 50m", 6.50);
        Item item45 = new Item(45, "Papel Toalha 2 rolos", 8.99);
        Item item46 = new Item(46, "Achocolatado Nescau 400g", 12.49);
        Item item47 = new Item(47, "Leite Condensado 395g", 7.99);
        Item item48 = new Item(48, "Creme de Leite 200g", 4.29);
        Item item49 = new Item(49, "Milho Verde em Lata 170g", 4.99);
        Item item50 = new Item(50, "Ervilha em Lata 170g", 4.79);

        Carrinho meuCarrinho=new Carrinho();
        meuCarrinho.adicionarAoCarrinho(item48);
        meuCarrinho.adicionarAoCarrinho(item15);
        meuCarrinho.adicionarAoCarrinho(item1);
        meuCarrinho.adicionarAoCarrinho(item35);
        meuCarrinho.adicionarAoCarrinho(item27);
        meuCarrinho.adicionarAoCarrinho(item22);
        meuCarrinho.removerDoCarrinho(22);

        meuCarrinho.total();

    }
}