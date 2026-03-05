package com.mysite.core.servlets;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.HttpConstants;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletResourceTypes;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.Servlet;
import java.io.IOException;


@Component(service = Servlet.class)
@SlingServletResourceTypes(
        resourceTypes = "mysite/components/api/products",
        methods = HttpConstants.METHOD_GET,
        extensions = "json"
)
public class ProductsServlet extends SlingSafeMethodsServlet {

    private static final Logger LOG = LoggerFactory.getLogger(ProductsServlet.class);
    private final Gson gson= new GsonBuilder().setPrettyPrinting().create();
    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)  {

        LOG.info("ProductsServlet invoked for {}", request.getResource().getPath());


        try{
            JsonArray items = new JsonArray();

            JsonObject p1 = new JsonObject();
            p1.addProperty("id", "p1");
            p1.addProperty("name", "Personal Loan");
            items.add(p1);

            JsonObject result = new JsonObject();
            result.add("items", items);

            response.getWriter().write(gson.toJson(result));
        } catch (IOException e) {
           LOG.error("Failed generating products JSON",e);
           response.setStatus(SlingHttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }

    }
}
