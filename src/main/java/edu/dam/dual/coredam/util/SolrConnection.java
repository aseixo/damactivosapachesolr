package edu.dam.dual.coredam.util;
import org.apache.solr.client.solrj.SolrClient;
import org.apache.solr.client.solrj.impl.HttpSolrClient;

public class SolrConnection {
    private static final String SOLR_URL = "http://localhost:8983/solr";

    public static SolrClient getClient() {
        return new HttpSolrClient.Builder(SOLR_URL).build();
    }

    public static SolrClient getCoreClient(String coreName) {
        return new HttpSolrClient.Builder(SOLR_URL + "/" + coreName).build();
    }
}