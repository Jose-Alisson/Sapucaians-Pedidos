package br.sapucaians.services;

import br.sapucaians.dto.ProductSummaryDTO;
import br.sapucaians.exception.causable.ErrDataTransfer;
import br.sapucaians.model.Product;
import br.sapucaians.repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Value("${api.path.dir}")
    private String PATH_DIR;

    @Autowired
    private ProductRepository repository;

    @Autowired
    private OrderService orderService;

    private final ModelMapper mapper = new ModelMapper();


    public Product create(Product o) {
        return repository.save(o);
    }


    public Product update(Long id, Product product) {
        Optional<Product> produto_ = repository.findById(id);

        if(produto_.isPresent()){
            Product product_ = Product.builder()
                    .id(id)
                    .name(product.getName())
                    .category(product.getCategory())
                    .photoUrl(product.getPhotoUrl())
                    .description(product.getDescription())
                    .price(product.getPrice())
                    .available(product.isAvailable())
                    .visible(product.isVisible())
                    .managers(product.getManagers())
                    .build();

            //productDTO.getAdditional().stream().map(manager -> mapper.map(manager, AdditionalManager.class)).toList()

            System.out.println(product_);
            return repository.save(product_);
        }

        throw new ErrDataTransfer("Produto de ID: %d não encontrado!".formatted(id), HttpStatus.NOT_FOUND);
    }

    public void disable(Long id) {
        Optional<Product> produto_ = repository.findById(id);

        if(produto_.isPresent()){
            //orderService.removeAmountsByProductId(id);
            repository.deleteById(id);
            return;
        }
        throw new ErrDataTransfer("Produto de ID: %d não encontrado!".formatted(id), HttpStatus.NOT_FOUND);
    }

    public void delete(Long id) {
        Optional<Product> produto_ = repository.findById(id);

        if(produto_.isPresent()){
            //orderService.removeAmountsByProductId(id);
            repository.setDisable(id);
            return;
        }
        throw new ErrDataTransfer("Produto de ID: %d não encontrado!".formatted(id), HttpStatus.NOT_FOUND);
    }


    public Product get(Long id) {
        Optional<Product> produto_ = repository.findById(id);

        if(produto_.isPresent()){
            return produto_.get();
        }

        throw new ErrDataTransfer("Produto de ID: %d não encontrado!".formatted(id), HttpStatus.NOT_FOUND);
    }


    public List<ProductSummaryDTO> getAll() {
        List<Product> produtos = repository.findAll();

        if(produtos.isEmpty()) {
            throw new ErrDataTransfer("Lista de produtos vazia!", HttpStatus.NO_CONTENT);
        } else {
            return produtos.stream().map(p -> mapper.map(p, ProductSummaryDTO.class)).toList();
        }
    }

    public List<ProductSummaryDTO> getAllNoDisabled(){
        List<Product> produtos = repository.findAllNoDisabled();

        if(produtos.isEmpty()) {
            throw new ErrDataTransfer("Lista de produtos vazia!", HttpStatus.NO_CONTENT);
        } else {
            return produtos.stream().map(p -> mapper.map(p, ProductSummaryDTO.class)).toList();
        }
    }

    public List<ProductSummaryDTO> getAllNoDisabledAndVisible(){
        List<Product> produtos = repository.findAllNoDisabledAndVisible();

        if(produtos.isEmpty()) {
            throw new ErrDataTransfer("Lista de produtos vazia!", HttpStatus.NO_CONTENT);
        } else {
            return produtos.stream().map(p -> mapper.map(p, ProductSummaryDTO.class)).toList();
        }
    }

    public List<Product> search(String s, boolean visible) {
        return repository.search(s, visible);
    }

    public Resource download(long id) {
        Optional<Product> produto_ = repository.findById(id);

        if(produto_.isPresent()){

            if(produto_.get().getPhotoUrl() == null){
                throw new ResponseStatusException(HttpStatus.NO_CONTENT);
            }

            try {
                Path filePath = Paths.get(PATH_DIR).resolve(produto_.get().getPhotoUrl()).normalize();
                Resource resource = new UrlResource(filePath.toUri());

                if (resource.exists() || resource.isReadable()) {
                    return resource;
                } else {
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND);
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    public String upload(MultipartFile file) {

        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Arquivo vazio");
        }

        try {
            Path path = Paths.get(PATH_DIR, file.getOriginalFilename())
                    .normalize()
                    .toAbsolutePath();


            Files.createDirectories(path.getParent());

            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, path, StandardCopyOption.REPLACE_EXISTING);
            }

            return file.getOriginalFilename();
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Falha no upload: " + e.getMessage());
        }
    }

    public List<String> listFiles() {
        List<String> fileList = new ArrayList<>();

        // Cria o objeto File para o diretório
        File directory = new File(PATH_DIR);

        // Verifica se o diretório existe e é um diretório válido
        if (directory.exists() && directory.isDirectory()) {
            // Lista todos os arquivos e subdiretórios
            File[] files = directory.listFiles();

            if (files != null) {
                for (File file : files) {
                    // Adiciona o nome dos arquivos ou diretórios à lista
                    fileList.add(file.getName());
                }
            } else {
                throw new ResponseStatusException(HttpStatus.NO_CONTENT, "Lista de arquivos no diretório vazia.");
            }
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Diretório não encontrado ou não é um diretório válido.");
        }

        return fileList;
    }
}
