package aula_03_tentativa2;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<Item> items;

    public Inventario(){
        this.items = new ArrayList<>();
    }
    public void adicionarItem(String nome,String categoria,int quantidade){
        items.add(new Item(nome,categoria,quantidade));
    }
    public void removerItem(String nome){
        for (int i = 0; i < items.size(); i++){
            Item item = items.get(i);
            if (item.getNome().equalsIgnoreCase(nome));
            items.remove(i);
            break;
        }
    }
    public void listarItem(){
        for (Item item : items)
            System.out.println(item);
    }
}
