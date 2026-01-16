package edu.dam.dual.coredam.util;

import org.apache.solr.client.solrj.SolrClient;
import org.apache.solr.client.solrj.SolrServerException;
import org.apache.solr.client.solrj.request.schema.SchemaRequest;
import org.apache.solr.client.solrj.response.UpdateResponse;
import org.apache.solr.common.SolrInputDocument;

import java.io.IOException;
import java.util.Date;
import java.util.UUID;

public class App {

    public static void main(String[] args) {
        SolrClient solrClient = SolrConnection.getCoreClient("damcore");
        SolrInputDocument document = new SolrInputDocument();
        document.addField("id", UUID.randomUUID().toString());
        document.addField("title", "Documento en coredam nacional");
        document.addField("content", "A loita popular há derrotar á Altri");
        document.addField("category", "ecoloxía");
        document.addField("url", "/home/coredam/ecoloxia/altri123.txt");
        document.addField("date", new Date());

        try {
            UpdateResponse response = solrClient.add(document);
        } catch (SolrServerException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            solrClient.commit();
        } catch (SolrServerException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            solrClient.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
