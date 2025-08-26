package com.example.mydropwizardapp;

import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import java.io.IOException;
import com.opencsv.exceptions.CsvException;

// Everything starts from here- this is the main entry point of our app.
public class SellerApplication extends Application<SellerConfiguration> {

    public static void main(final String[] args) throws Exception {
        new SellerApplication().run(args);
    }

    @Override
    public String getName() {
        return "seller-management-app";
    }

    @Override
    public void initialize(final Bootstrap<SellerConfiguration> bootstrap) {

    }

    @Override
    public void run(final SellerConfiguration configuration,
                    final Environment environment) throws IOException, CsvException {
        // Create the DAO instance, passing it the CSV file path from the configuration.
        final SellerDAO dao = new SellerDAO(configuration.getCsvFilePath());

        // Create the resource instance, passing it the DAO as a dependency.
        final SellerResource resource = new SellerResource(dao);

        // Register the resource with the Dropwizard environment. This is what makes our API endpoints available.
        environment.jersey().register(resource);
    }
}