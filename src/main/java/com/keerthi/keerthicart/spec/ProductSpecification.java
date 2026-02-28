package com.keerthi.keerthicart.spec;

import org.springframework.data.jpa.domain.Specification;

import com.keerthi.keerthicart.entity.Product;

public class ProductSpecification {

	public static Specification<Product> hasCategory(String category)
	{
		return (root,query,cb)-> category==null?null:cb.equal(root.get("category"), category);
	}
	public static Specification<Product> priceBetween(Double minvalue,Double maxvalue)
	{
		return (root,query,cb)->{
			if(minvalue==null&&maxvalue==null) return null;
			if(minvalue==null) return cb.lessThanOrEqualTo(root.get("price"), maxvalue);
			if(maxvalue==null) return cb.greaterThanOrEqualTo(root.get("price"), minvalue);
			return cb.between(root.get("price"), minvalue, maxvalue);
			
		};
	}
	public static Specification <Product> hasNameorDescription(String keyword)
	{
		return (root,quuery,cb)->{
			if(keyword==null || keyword.isEmpty()) return null;
			return cb.or(cb.like(root.get("name"),"%"+keyword.toLowerCase()+"%"),
					cb.like(root.get("description"), "%"+keyword.toLowerCase()+"%"));
			
		};
	}
	public static Specification<Product> ratingGreaterthan(Double rating)
	{
		return (root,query,cb)-> rating==null?null: cb.greaterThanOrEqualTo(root.get("ratings"), rating);
	}
}
