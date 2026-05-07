package com.example.shopping.usermodel;
import jakarta.persistence.*;

	@Entity
	public class Ordermodel {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long orderid;   

		@ManyToOne
	    private Usermodel user;

	    @ManyToOne
	    private Productmodel product;

	    private int quantity;

	    private String status; 

	    public Ordermodel() {}

	    public Ordermodel(Usermodel user, Productmodel product, int quantity) {
	        this.user = user;
	        this.product = product;
	        this.quantity = quantity;
	        this.status = "PLACED";
	    }

	    public Long getOrderid() {
			return orderid;
		}

		public void setOrderid(Long orderid) {
			this.orderid = orderid;
		}

		public Usermodel getUser() {
			return user;
		}

		public void setUser(Usermodel user) {
			this.user = user;
		}

		public Productmodel getProduct() {
			return product;
		}

		public void setProduct(Productmodel product) {
			this.product = product;
		}

		public int getQuantity() {
			return quantity;
		}

		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		

	    
	}

