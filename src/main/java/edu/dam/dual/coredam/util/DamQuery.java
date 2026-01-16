package edu.dam.dual.coredam.util;
import org.apache.solr.client.solrj.SolrClient;
import org.apache.solr.client.solrj.SolrQuery;
import org.apache.solr.client.solrj.SolrServerException;
import org.apache.solr.client.solrj.response.QueryResponse;
import org.apache.solr.common.SolrDocumentList;

import java.io.IOException;

public class DamQuery {

    public static void main(String[] args) {

        SolrClient solrClient = SolrConnection.getCoreClient("damcore");
        SolrQuery query = new SolrQuery();
        query.setQuery("title:Documento~");
        query.setFields("id", "content", "category", "url");
        query.setHighlight(true);
        query.addHighlightField("content");
        query.setHighlightSimplePre("[[");
        query.setHighlightSimplePost("]]");
        QueryResponse response = null;
        try {
            response = solrClient.query(query);
        } catch (SolrServerException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        SolrDocumentList results = response.getResults();
        System.out.println("Excutando " + query.getQuery());
        System.out.println("Total resultados " + results.getMaxScore());
        results.stream().forEach(System.out::println);
        try {
            solrClient.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
