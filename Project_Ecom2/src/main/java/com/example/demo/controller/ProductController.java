package com.example.demo.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.ProductDto;
import com.example.demo.service.CategoryService;
import com.example.demo.service.ImageService;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final RoleController roleController;
	
	@Autowired
	CategoryService categoryService;
	
	@Autowired
	ProductService productService;
	
	@Autowired
   ImageService imageService;
	
	@Value("${project.image}")
	String path;

    ProductController(RoleController roleController) {
        this.roleController = roleController;
    }
    @PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/")
	public ResponseEntity<ProductDto> create(@RequestBody ProductDto dto, @RequestParam("cat") Long id) {
		 dto.setCategory(categoryService.retrive(id));
		  ProductDto created = productService.create(dto);
		  return new ResponseEntity<>(created, HttpStatus.CREATED);
	}
    @PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/")
	public ResponseEntity<List<ProductDto>> list(
			@RequestParam(defaultValue = "0",name="page" ) int page,
			@RequestParam(defaultValue = "1", name="size") int size,
			@RequestParam(defaultValue = "name" ,name="sortby") String sortby,
			@RequestParam(defaultValue = "asc" ,name = "sortdir") String sortdir
			) {	
		 List<ProductDto> dtos =    productService.list(page, size, sortby, sortdir);
		 dtos.stream().map(p->{
				p.setImage("localhost:8080/product/image/"+p.getImage());
				return p;
			}).collect(Collectors.toList());
		 return new ResponseEntity<>(dtos, HttpStatus.OK);
	}
    @PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/{id}")
	public ResponseEntity<ProductDto> retrive(@PathVariable("id") Long id) {
	ProductDto dto = 	productService.retirive(id);
	return new ResponseEntity<>(dto,  HttpStatus.OK);
	}
    @PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<ProductDto> update(@RequestBody ProductDto dto, @PathVariable("id") Long id, @RequestParam("cat") Long cid ) {
		dto.setCategory(categoryService.retrive(cid));
		 ProductDto  updated = productService.update(dto, cid);
		 return new ResponseEntity<>(updated, HttpStatus.CREATED);
	}
    @PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<String> destroy(@PathVariable("id") Long id){
		productService.delete(id);
		return  ResponseEntity.ok("Product deleted successfully");
	}
  
	@PostMapping("/image/{pid}")
	public ResponseEntity<ProductDto> uploadImage(  @PathVariable("pid")  Long pid, @RequestParam("file") MultipartFile file) {
		System.out.println(path);
		 ProductDto 	dto =    productService.retirive(pid);
		    String filename =  imageService.uploadImage(path, file);
		    dto.setImage(filename);
		    
		    ProductDto updated =    productService.update(dto, pid);
		    return new ResponseEntity<>(updated, HttpStatus.CREATED);
	}

	@GetMapping("/image/{imageName}")
	public ResponseEntity<byte[]> getImage(@PathVariable  String imageName) throws IOException {
		
	  String fullpath = path + File.separator + imageName;
	  
	  byte[]  image = Files.readAllBytes(Paths.get(fullpath));
	  String contentType = Files.probeContentType(Paths.get(fullpath));
	  
	  return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType)).body(image);
	}
	
}
