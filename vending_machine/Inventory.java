
import java.util.*;
public class Inventory {
    ArrayList<Product> productList  = new ArrayList<>();

    public void addProduct(Product product)
    {
        productList.add(product);
    }

    public Product getProduct(String name)
    {
        for(int i=0; i<productList.size(); i++)
        {
            if(productList.get(i).getName()==name)
            {
                if(productList.get(i).getQuantity()>0)
                {
                    return productList.get(i);
                }
            }
        }
        return null;
    }

    public void reduceStock(String name)
    {
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getName() == name) {
                if (productList.get(i).getQuantity() > 0) {
                    int quantity = productList.get(i).getQuantity();
                    productList.get(i).setQuantity(quantity--);
                }
            }
        }
    }

    public void restore(String name)
    {
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getName() == name) {
                if (productList.get(i).getQuantity() > 0) {
                    int quantity = productList.get(i).getQuantity();
                    productList.get(i).setQuantity(quantity++);
                }
            }
        }
    }


}
