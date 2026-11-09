package tm.bgb.javaholic.easy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static tm.bgb.javaholic.easy.DetermineIfBinaryTreeIsHeightBalanced.TreeNode;

class DetermineIfBinaryTreeIsHeightBalancedTest {

    private static Stream<Arguments> isBalancedTestDataProvider() {
        return Stream.of(
                Arguments.of(null, true),
                Arguments.of(
                        new TreeNode(3,
                                new TreeNode(9),
                                new TreeNode(20, new TreeNode(15), new TreeNode(7))),
                        true),
                Arguments.of(
                        new TreeNode(1,
                                new TreeNode(2,
                                        new TreeNode(3, new TreeNode(4), new TreeNode(4)),
                                        new TreeNode(3)),
                                new TreeNode(2)),
                        false
                )
        );
    }

    @ParameterizedTest
    @MethodSource("isBalancedTestDataProvider")
    void isBalanced(TreeNode root, boolean expected) {
        var actual = DetermineIfBinaryTreeIsHeightBalanced.isBalanced(root);

        assertThat(actual).isEqualTo(expected);
    }
}