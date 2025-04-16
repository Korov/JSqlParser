/*-
 * #%L
 * JSQLParser library
 * %%
 * Copyright (C) 2004 - 2025 JSQLParser
 * %%
 * Dual licensed under GNU LGPL 2.1 or Apache License 2.0
 * #L%
 */
package net.sf.jsqlparser.statement.optimize;

import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserManager;
import net.sf.jsqlparser.schema.Table;
import org.junit.jupiter.api.Test;

import java.io.StringReader;

import static net.sf.jsqlparser.test.TestUtils.assertDeparse;
import static net.sf.jsqlparser.test.TestUtils.assertSqlCanBeParsedAndDeparsed;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author zhu.lei
 * @date 2025-04-16 10:36
 */
public class OptimizeTest {
    private CCJSqlParserManager parserManager = new CCJSqlParserManager();

    @Test
    public void testOptimize() throws JSQLParserException {
        String statement = "OptImiZe TAbLE my_table";
        Optimize optimize = (Optimize) parserManager.parse(new StringReader(statement));
        assertEquals("my_table", optimize.getTable().getFullyQualifiedName());
        assertEquals(statement.toUpperCase(), optimize.toString().toUpperCase());

        statement = "OptImiZe   TAbLE    my_table";
        String toStringStatement = "OptImiZe TAbLE my_table";
        optimize = (Optimize) parserManager.parse(new StringReader(statement));
        assertEquals("my_table", optimize.getTable().getName());
        assertEquals(toStringStatement.toUpperCase(), optimize.toString().toUpperCase());

        statement = "OPTIMIZE TABLE my_table";
        optimize = (Optimize) parserManager.parse(new StringReader(statement));
        assertEquals(statement, optimize.toString());
    }

    @Test
    public void testOptimizeDeparse() throws JSQLParserException {
        String statement = "OPTIMIZE TABLE my_table";
        assertSqlCanBeParsedAndDeparsed(statement);
        assertDeparse(new Optimize()
                .withTable(new Table("my_table")), statement);
    }
}
