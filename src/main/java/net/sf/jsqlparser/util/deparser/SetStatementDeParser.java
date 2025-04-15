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

    private ExpressionVisitor<StringBuilder> expressionVisitor;

    public SetStatementDeParser(ExpressionVisitor<StringBuilder> expressionVisitor,
            StringBuilder buffer) {
        super(buffer);
        this.expressionVisitor = expressionVisitor;
    }

    @Override
    public void deParse(SetStatement set) {
        builder.append("SET ");
        if (set.getEffectParameter() != null) {
            builder.append(set.getEffectParameter()).append(" ");
        }
        if (set.getTable() != null) {
            builder.append("IDENTITY_INSERT ").append(set.getTable()).append(" ");
            if (Objects.equals(set.getOn(), Boolean.TRUE)) {
                builder.append("ON");
            } else {
                builder.append("OFF");
            }
        }
        for (int i = 0; i < set.getCount(); i++) {
            if (i > 0) {
                builder.append(", ");
            }
            builder.append(set.getName(i));
            if (set.isUseEqual(i)) {
                builder.append(" =");
            }
            builder.append(" ");
            List<Expression> expressions = set.getExpressions(i);
            for (int j = 0; j < expressions.size(); j++) {
                if (j > 0) {
                    builder.append(", ");
                }
                expressions.get(j).accept(expressionVisitor, null);
            }
        }

    }

    public ExpressionVisitor<StringBuilder> getExpressionVisitor() {
        return expressionVisitor;
    }

    public void setExpressionVisitor(ExpressionVisitor<StringBuilder> visitor) {
        expressionVisitor = visitor;
    }
}
