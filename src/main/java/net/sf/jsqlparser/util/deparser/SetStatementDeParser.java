/*-
 * #%L
 * JSQLParser library
 * %%
 * Copyright (C) 2004 - 2019 JSQLParser
 * %%
 * Dual licensed under GNU LGPL 2.1 or Apache License 2.0
 * #L%
 */
package net.sf.jsqlparser.util.deparser;

import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.ExpressionVisitor;
import net.sf.jsqlparser.statement.SetStatement;

import java.util.List;
import java.util.Objects;

public class SetStatementDeParser extends AbstractDeParser<SetStatement> {

    private ExpressionVisitor expressionVisitor;

    public SetStatementDeParser(ExpressionVisitor expressionVisitor, StringBuilder buffer) {
        super(buffer);
        this.expressionVisitor = expressionVisitor;
    }

    @Override
    public void deParse(SetStatement set) {
        buffer.append("SET ");
        if (set.getEffectParameter() != null) {
            buffer.append(set.getEffectParameter()).append(" ");
        }
        if (set.getTable() != null) {
            buffer.append("IDENTITY_INSERT ").append(set.getTable()).append(" ");
            if (Objects.equals(set.getOn(), Boolean.TRUE)) {
                buffer.append("ON");
            } else {
                buffer.append("OFF");
            }
        }
        for (int i = 0; i < set.getCount(); i++) {
            if (i > 0) {
                buffer.append(", ");
            }
            buffer.append(set.getName(i));
            if (set.isUseEqual(i)) {
                buffer.append(" =");
            }
            buffer.append(" ");
            List<Expression> expressions = set.getExpressions(i);
            for (int j = 0; j < expressions.size(); j++) {
                if (j > 0) {
                    buffer.append(", ");
                }
                expressions.get(j).accept(expressionVisitor);
            }
        }

    }

    public ExpressionVisitor getExpressionVisitor() {
        return expressionVisitor;
    }

    public void setExpressionVisitor(ExpressionVisitor visitor) {
        expressionVisitor = visitor;
    }
}
