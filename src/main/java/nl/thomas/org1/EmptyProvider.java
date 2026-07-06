package nl.thomas.org1;

import ca.uhn.fhir.rest.annotation.Metadata;
import ca.uhn.fhir.rest.api.MethodOutcome;
import ca.uhn.fhir.rest.server.IResourceProvider;
import org.hl7.fhir.dstu3.model.Patient;

import java.util.Collections;
import java.util.List;

public class EmptyProvider implements IResourceProvider {

    @Override
    public Class<Patient> getResourceType() {
        return Patient.class;
    }
}
