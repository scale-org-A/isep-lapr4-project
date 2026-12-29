package shodrone.base.showproposal.domain;

import org.junit.jupiter.api.Test;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.proposaltemplate.domain.TemplateContent;
import shodrone.base.proposaltemplate.domain.TemplateName;

import static org.junit.jupiter.api.Assertions.*;

class ProposalTemplateTest {

    @Test
    void testCreationWithValidValues() {
        var name = new TemplateName("Show Template");
        var content = new TemplateContent("content");
        var plugin = "PORTUGUESE";

        var template = new ProposalTemplate(name, content, plugin);

        assertEquals(name, template.getName());
        assertEquals(content, template.getContent());
        assertEquals(plugin, template.getPlugin());
        assertTrue(template.isActive());
        assertNotNull(template.getCreationDate());
    }


    @Test
    void testToStringContainsFields() {
        var name = new TemplateName("Show");
        var content = new TemplateContent("Cool drones");
        var plugin = "pluginZ";

        var template = new ProposalTemplate(name, content, plugin);

        String result = template.toString();
        assertTrue(result.contains("Show"));
        assertTrue(result.contains("pluginZ"));
        assertTrue(result.contains("creationDate"));
    }


    @Test
    void testValidTemplateContent() {
        TemplateContent content = new TemplateContent("This is a drone show template.");
        assertEquals("This is a drone show template.", content.toString());
    }


    @Test
    void testTemplateContentEquality() {
        TemplateContent c1 = new TemplateContent("Content A");
        TemplateContent c2 = new TemplateContent("Content A");
        assertEquals(c1, c2);
        assertEquals(c1.hashCode(), c2.hashCode());
    }

    @Test
    void testValueOfFactory() {
        TemplateContent content = TemplateContent.valueOf("Factory content");
        assertEquals("Factory content", content.toString());
    }

    @Test
    void testValidTemplateName() {
        TemplateName name = new TemplateName("Valid Name");
        assertEquals("Valid Name", name.toString());
    }

    @Test
    void testTemplateNameCannotBeEmpty() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new TemplateName("");
        });
        assertTrue(exception.getMessage().contains("template name cannot be empty"));
    }

    @Test
    void testTemplateNameTooShort() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new TemplateName("ab");
        });
        assertTrue(exception.getMessage().contains("template name should at least have more than 2 characters"));
    }

    @Test
    void testTemplateNameEquality() {
        TemplateName name1 = new TemplateName("Show1");
        TemplateName name2 = new TemplateName("Show1");
        assertEquals(name1, name2);
        assertEquals(name1.hashCode(), name2.hashCode());
    }

    @Test
    void testValueOfFactoryName() {
        TemplateName name = TemplateName.valueOf("Festival");
        assertEquals("Festival", name.toString());
    }
}


