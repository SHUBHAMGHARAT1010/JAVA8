package consumer_interface;

import java.util.function.ObjIntConsumer;

class Product {

	String name;
	int stock;

	public Product(String name, int stock) {
		this.name = name;
		this.stock = stock;
	}
}

public class ObjIntConsumerExample {

	public static void main(String[] args) {

		ObjIntConsumer<Product> addStock = (product, amount) -> {
			product.stock += amount;
			System.out.println("Updated the stock for the product :" + product.name + " : " + product.stock);

		};

		addStock.accept(new Product("Apple", 10000), 20000);
	}
}
