package org.bashpile.core.bast.expressions

import org.bashpile.core.bast.BastNode
import org.bashpile.core.engine.RenderOptions

/**
 * This syntax draps into literal Bash.
 *
 * Inspired by C's ability to drop into assembly.
 *
 * `b(cd)` becomes `cd`
 */
class RawBashBastNode(children: List<BastNode> = listOf()) : BastNode(children.toMutableList()) {
    override fun render(options: RenderOptions): String {
        return children.joinToString("") { it.render(options.unquoted()) }
    }

    override fun replaceChildren(nextChildren: List<BastNode>): RawBashBastNode {
        return RawBashBastNode(nextChildren.map { it.deepCopy() })
    }
}
