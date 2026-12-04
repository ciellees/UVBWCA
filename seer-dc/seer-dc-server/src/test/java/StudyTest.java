import lombok.Data;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @Author lijiao
 * @Date 2026-11-19 20:29
 */
public class StudyTest {
    /**
     * Function<T,R>
     * T（Type）：输入参数的类型
     * R（Result）：返回结果的类型
     * 核心思想：把「一种类型的数据」转换成「另一种类型的数据」
     * <p>
     * apply —— 执行转换
     * 抽象方法：接收 T，返回 R
     * R apply(T t)
     */
    @Test
    public void testFuncApply() {
        // 定义：输入 String，输出 Integer（求字符串长度）
        Function<String, Integer> func = s -> s.length();
        // 调用，结果：5
        Integer result = func.apply("hello");
        System.out.println(result);
    }

    // andThen —— 先做我，再做别人（顺序执行）
    @Test
    public void testFuncAndThen() {
        Function<Integer, Integer> plus1 = i -> i + 1;
        Function<Integer, Integer> times2 = i -> i * 2;
        // 先 (5+1)=6，再 6*2=12
        Function<Integer, Integer> chain = plus1.andThen(times2);
        System.out.println(chain.apply(5));
    }

    // compose —— 先做别人，再做我（逆序执行）
    @Test
    public void testFuncCompose() {
        Function<Integer, Integer> plus1 = i -> i + 1;
        Function<Integer, Integer> times2 = i -> i * 2;
        // 先 5*2=10，再 (10+1)=11
        Function<Integer, Integer> chain = plus1.compose(times2);
        System.out.println(chain.apply(5));
    }

    // 使用场景 1: Stream 中的 map 转换（提取每个用户的姓名，收集成一个字符串列表‌）
    @Test
    public void testFunc1() {
        List<User> userList = Arrays.asList(new User(1, "hello"), new User(2, "world"));
        System.out.println("userList = " + userList);
        List<String> names = userList.stream()
                .map(User::getName) // 方法引用，本质就是 Function<User, String>，也可写作 (User user) -> user.getName()
                .collect(Collectors.toList());
        // 等价于匿名内部类
        // List<String> names = userList.stream()
        //         .map(new Function<User, String>() {
        //             @Override
        //             public String apply(User user) {
        //                 return user.getName();
        //             }
        //         })
        //         .collect(Collectors.toList());
        System.out.println("names = " + names);
    }

    // 使用场景 2: Collectors.toMap 的 value 映射
    @Test
    public void testFunc2() {
        List<User> userList = Arrays.asList(new User(1, "hello"), new User(2, "world"));
        System.out.println("userList = " + userList);
        Map<Integer, String> map = userList.stream()
                .collect(Collectors.toMap(
                        User::getId, // Function 生成 key
                        User::getName)); // Function 生成 value
        System.out.println("map = " + map);
    }

    // 使用场景 3: 作为方法参数，实现「策略」传递
    @Test
    public void testFunc3() {
        // 调用，计算List中每个字符串的长度
        List<Integer> lengths = convert(Arrays.asList("hello", "world"), String::length);
        System.out.println("lengths = " + lengths);
    }
    private <T, R> List<R> convert(List<T> list, Function<T, R> mapper) {
        List<R> result = new ArrayList<>();
        for (T item : list) {
            result.add(mapper.apply(item)); // 调用传入的转换逻辑
        }
        return result;
    }

    @Data
    class User {
        private Integer id;
        private String name;

        public User(Integer id, String name) {
            this.id = id;
            this.name = name;
        }
    }
}