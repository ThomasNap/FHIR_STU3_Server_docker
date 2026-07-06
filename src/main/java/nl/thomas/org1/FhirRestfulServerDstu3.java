package nl.thomas.org1;

import ca.uhn.fhir.context.FhirContext;
import ca.uhn.fhir.jpa.provider.dstu3.JpaSystemProviderDstu3;
import ca.uhn.fhir.rest.server.IResourceProvider;
import ca.uhn.fhir.rest.server.RestfulServer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;
import ca.uhn.fhir.rest.api.EncodingEnum;

import javax.servlet.annotation.WebServlet;
import java.util.List;

@WebServlet(urlPatterns = {"/fhir/*"}, displayName = "FHIR DSTU3 Server")
public class FhirRestfulServerDstu3 extends RestfulServer {

    @Autowired
    private JpaSystemProviderDstu3 mySystemProvider;

    @Autowired
    private List<IResourceProvider> myResourceProviders;

    @Override
    protected void initialize() {

        // DSTU3 context
        setFhirContext(FhirContext.forDstu3());

        // Laat Spring @Autowired werken in deze servlet
        SpringBeanAutowiringSupport.processInjectionBasedOnCurrentContext(this);

        // Registreer alle JPA resource providers
        setResourceProviders(myResourceProviders);

        // Registreer de system provider (/$everything, $validate, etc.)
        registerProvider(mySystemProvider);

        // server stuurt standaard JSON terug. Voorkomt download prompt
        setDefaultResponseEncoding(EncodingEnum.JSON);

        // altijd pretty print
        setDefaultPrettyPrint(true);
    }
}
