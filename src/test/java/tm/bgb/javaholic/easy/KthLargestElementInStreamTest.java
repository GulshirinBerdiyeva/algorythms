package tm.bgb.javaholic.easy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class KthLargestElementInStreamTest {

    private static Stream<Arguments> kthLargestTestDataProvider() {
        return Stream.of(
                Arguments.of(
                        3,
                        new int[]{4, 5, 8, 2},
                        new int[]{3, 5, 10, 9, 4},
                        List.of(4, 5, 5, 8, 8)
                ),
                Arguments.of(
                        4,
                        new int[]{7, 7, 7, 7, 8, 3},
                        new int[]{2, 10, 9, 9},
                        List.of(7, 7, 7, 8)
                ),
                Arguments.of(
                        1,
                        new int[]{},
                        new int[]{-3, -2, -4, 0, 4},
                        List.of(-3, -2, -2, 0, 4)
                ),
                Arguments.of(
                        2,
                        new int[]{0},
                        new int[]{-1, 1, -2, -4, 3},
                        List.of(-1, 0, 0, 0, 1)
                )
        );
    }

    @ParameterizedTest
    @MethodSource("kthLargestTestDataProvider")
    void kthLargest(int k, int[] nums, int[] params, List<Integer> expected) {
        var kthLargest = new KthLargestElementInStream.KthLargest(k, nums);

        var actual = Arrays.stream(params)
                .mapToObj(kthLargest::add)
                .toList();

        assertThat(actual).isEqualTo(expected);
    }

}