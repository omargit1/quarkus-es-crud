package com.example.service;

import com.example.dto.ProductDto;
import com.example.dto.ElasticsearchResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.elasticsearch.client.Request;
import org.elasticsearch.client.Response;
import org.elasticsearch.client.RestClient;
import org.apache.http.util.EntityUtils;
import org.jboss.logging.Logger;
import java.util.UUID;
import java.util.List;
import java.util.ArrayList;

@ApplicationScoped
public class ProductService {

    private static final Logger LOG = Logger.getLogger(ProductService.class);
    private static final String INDEX = "products";

    @Inject
    RestClient restClient;

    ObjectMapper mapper = new ObjectMapper();

    public ProductDto save(String id, Object product) throws Exception {
        LOG.infof("Service: Sauvegarde du produit avec ID %s", id);
        Request request = new Request("PUT", "/" + INDEX + "/_doc/" + id);
        request.setJsonEntity(mapper.writeValueAsString(product));
        Response response = restClient.performRequest(request);
        EntityUtils.toString(response.getEntity());
        LOG.infof("Service: Produit %s sauvegardé avec succès", id);
        
        ProductDto savedProduct = (ProductDto) product;
        savedProduct.id = id;
        return savedProduct;
    }

    public ProductDto findById(String id) throws Exception {
        LOG.infof("Service: Recherche du produit avec ID %s", id);
        Request request = new Request("GET", "/" + INDEX + "/_doc/" + id);
        Response response = restClient.performRequest(request);
        String result = EntityUtils.toString(response.getEntity());
        
        ElasticsearchResponse esResponse = mapper.readValue(result, ElasticsearchResponse.class);
        ProductDto product = new ProductDto();
        product.id = esResponse.get_id() != null ? esResponse.get_id() : id;
        
        if (esResponse.get_source() != null) {
            ElasticsearchResponse.Source source = esResponse.get_source();
            product.name = source.name;
            product.description = source.description;
            product.price = source.price;
            product.reference = source.reference;
        }
        
        LOG.infof("Service: Produit %s trouvé", id);
        return product;
    }

    public String delete(String id) throws Exception {
        LOG.infof("Service: Suppression du produit avec ID %s", id);
        Request request = new Request("DELETE", "/" + INDEX + "/_doc/" + id);
        Response response = restClient.performRequest(request);
        EntityUtils.toString(response.getEntity());
        LOG.infof("Service: Produit %s supprimé", id);
        return "Produit supprimé avec succès";
    }

    public List<ProductDto> search(String keyword) throws Exception {
        LOG.infof("Service: Recherche de produits avec le mot-clé '%s'", keyword);
        Request request = new Request("GET", "/" + INDEX + "/_search");
        String query = "{\"query\":{\"match\":{\"name\":\"" + keyword + "\"}}}";
        request.setJsonEntity(query);
        Response response = restClient.performRequest(request);
        String result = EntityUtils.toString(response.getEntity());
        
        ElasticsearchResponse esResponse = mapper.readValue(result, ElasticsearchResponse.class);
        List<ProductDto> products = new ArrayList<>();
        
        if (esResponse.hits != null && esResponse.hits.hits != null) {
            for (ElasticsearchResponse.Hit hit : esResponse.hits.hits) {
                ProductDto product = new ProductDto();
                product.id = hit._id;
                product.name = hit._source.name;
                product.description = hit._source.description;
                product.price = hit._source.price;
                product.reference = hit._source.reference;
                products.add(product);
            }
        }
        
        LOG.infof("Service: Recherche terminée pour le mot-clé '%s' - %d résultats", keyword, products.size());
        return products;
    }

    public List<ProductDto> getAllProducts() throws Exception {
        LOG.info("Service: Récupération de tous les produits");
        Request request = new Request("GET", "/" + INDEX + "/_search");
        String query = "{\"query\":{\"match_all\":{}}}";
        request.setJsonEntity(query);
        Response response = restClient.performRequest(request);
        String result = EntityUtils.toString(response.getEntity());
        
        ElasticsearchResponse esResponse = mapper.readValue(result, ElasticsearchResponse.class);
        List<ProductDto> products = new ArrayList<>();
        
        if (esResponse.hits != null && esResponse.hits.hits != null) {
            for (ElasticsearchResponse.Hit hit : esResponse.hits.hits) {
                ProductDto product = new ProductDto();
                product.id = hit._id;
                product.name = hit._source.name;
                product.description = hit._source.description;
                product.price = hit._source.price;
                product.reference = hit._source.reference;
                products.add(product);
            }
        }
        
        LOG.infof("Service: Tous les produits récupérés - %d produits trouvés", products.size());
        return products;
    }

    public ProductDto create(ProductDto product) throws Exception {
        String id = UUID.randomUUID().toString();
        LOG.infof("Service: Création d'un nouveau produit avec ID %s", id);
        return save(id, product);
    }
}
