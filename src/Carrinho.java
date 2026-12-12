import java.util.ArrayList;

public class Carrinho {
    ArrayList<Item>itens;
    double total=0;
    public Carrinho(){
        itens=new ArrayList<>();
    }
    public void adicionarAoCarrinho(Item item){
        itens.add(item);
        System.out.println(item.getNome()+" adicionado com sucesso");
        total+=item.getPreco();
    }
    public void removerDoCarrinho(int codigo){
        for (int i=0;i<itens.size();i++){
            if(itens.get(i).getId()==codigo){
                System.out.println("Você removeu "+itens.get(i).getNome() +" do seu carrinho");
                total-=itens.get(i).getPreco();
                itens.remove(i);

            }
        }

    }
    public void total(){
        System.out.println("Total: R$"+total);
    }
}
