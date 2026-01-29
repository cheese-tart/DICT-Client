package ca.ubc.cs317.dict.net;

import ca.ubc.cs317.dict.model.Database;
import ca.ubc.cs317.dict.model.Definition;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DictionaryConnectionTest {
    @Test
    public void testBasicConnection() throws DictConnectionException {
        DictionaryConnection conn = new DictionaryConnection("dict.org");
        assertNotNull(conn);
    }

    @Test
    public void testGetDatabaseList() throws DictConnectionException {
        DictionaryConnection conn = new DictionaryConnection("dict.org");
        Map<String, Database> dbl = conn.getDatabaseList();
        assertTrue(dbl.size() > 0);
    }

    @Test
    public void testGetDefinition() throws DictConnectionException {
        DictionaryConnection conn = new DictionaryConnection("dict.org");
        Map<String, Database> dbl = conn.getDatabaseList();
        assertTrue(dbl.size() > 0);
        Database wn = dbl.get("wn");
        assertNotNull(wn);
        Collection<Definition> defs = conn.getDefinitions("parrot", wn);
        assertTrue(defs.size() > 0);
    }

    @Test
    public void testGetPemican() throws DictConnectionException {
        DictionaryCOnnection conn = new DictionaryConnection("dict.org");
        Database wn = new Database("wn", "WordNet (r) 3.0 (2006)");
        Collection<Definition> defs = conn. getDefinitions("pemican", wn);
        assertEquals(defs.size(), 1);
        Definition def = defs.iteration().next();
        assertEquals(def.getDefinition(),
            actual: "pemican\n" +
            "    n 1: lean dried meat pounded fine and mixed with melted fat;" +
            "         used especially by North American Indians [syn: {pemmican}," +
            "         {pemican}]");
    }
}
