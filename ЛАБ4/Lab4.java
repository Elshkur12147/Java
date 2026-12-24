import java.util.*;


public class Lab4 {

    public static void main(String[] args) {
        System.out.println(" Лабораторная №4 (Вариант 1) \n");

        //  Задание 1.2 — Хранилище (без null) 
        System.out.println(" Задание 1.2: Хранилище ");
        demoStorage();

        //  Задание 1.5 — Обобщённая линия 
        System.out.println("\n Задание 1.5: Обобщённая линия ");
        demoGenericLine();

        //  Задание 2.1 — Сдвинуть линию 
        System.out.println("\n Задание 2.1: Сдвинуть линию ");
        demoShiftLine();

        //  Задание 3.1 — Функция (map) 
        System.out.println("\n Задание 3.1: Функция (map) ");
        demoMap();

        //  Задание 3.2 — Фильтр 
        System.out.println("\n Задание 3.2: Фильтр ");
        demoFilter();

        //  Задание 3.3 — Сокращение (reduce) 
        System.out.println("\n Задание 3.3: Сокращение ");
        demoReduce();

        //  Задание 3.4 — Коллекционирование 
        System.out.println("\n Задание 3.4: Коллекционирование ");
        demoCollect();
    }

    //  1.2 Хранилище 
    static void demoStorage() {
        // числа, null → альтернатива 0
        Storage<Integer> s1 = new Storage<>(null);
        printStorage(s1, 0);

        // числа, 99 → альтернатива -1
        Storage<Integer> s2 = new Storage<>(99);
        printStorage(s2, -1);

        // строки, null → "default"
        Storage<String> s3 = new Storage<>(null);
        printStorage(s3, "default");

        // строки, "hello" → "hello world"
        Storage<String> s4 = new Storage<>("hello");
        printStorage(s4, "hello world");
    }

    static <T> void printStorage(Storage<T> storage, T alt) {
        T value = storage.get(alt);
        System.out.println("Получено: " + value);
    }

    //  1.5 Обобщённая линия 
    static void demoGenericLine() {
        Point3D a = new Point3D(1, 2, 3);
        Point3D b = new Point3D(4, 5, 6);
        GenericLine<Point3D> line3d = new GenericLine<>(a, b);
        System.out.println(line3d);
    }

    //  2.1 Сдвиг линии 
    static void demoShiftLine() {
        Point3D p1 = new Point3D(5, 0, 0);
        Point3D p2 = new Point3D(10, 0, 0);
        GenericLine<Point3D> line = new GenericLine<>(p1, p2);
        System.out.println("До сдвига: " + line);
        CollectionHelper.shiftLine(line);
        System.out.println("После сдвига (+10 по X): " + line);

        Point3D p3 = new Point3D(-7, 0, 0);
        Point3D p4 = new Point3D(0, 0, 0);
        GenericLine<Point3D> line2 = new GenericLine<>(p3, p4);
        System.out.println("До сдвига (отриц.): " + line2);
        CollectionHelper.shiftLine(line2);
        System.out.println("После сдвига (-10 по X): " + line2);
    }

    //  3.1 map 
    static void demoMap() {
        // 1. длины строк
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        List<Integer> lengths = CollectionHelper.map(strings, new ApplyFunction<String, Integer>() {
            public Integer apply(String s) {
                return s.length();
            }
        });
        System.out.println("Длины строк: " + lengths);

        // 2. абсолютные значения
        List<Integer> nums = Arrays.asList(1, -3, 7);
        List<Integer> abs = CollectionHelper.map(nums, new ApplyFunction<Integer, Integer>() {
            public Integer apply(Integer n) {
                return n < 0 ? -n : n;
            }
        });
        System.out.println("Абсолютные: " + abs);

        // 3. максимумы массивов
        List<int[]> arrays = Arrays.asList(
                new int[]{1, 5, 3},
                new int[]{-2, 0, 8},
                new int[]{4, 4, 4}
        );
        List<Integer> maxes = CollectionHelper.map(arrays, new ApplyFunction<int[], Integer>() {
            public Integer apply(int[] arr) {
                int m = arr[0];
                for (int v : arr) {
                    if (v > m) m = v;
                }
                return m;
            }
        });
        System.out.println("Максимумы массивов: " + maxes);
    }

    //  3.2 filter 
    static void demoFilter() {
        // 1. строки длиной >= 3
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        List<String> longStrings = CollectionHelper.filter(strings, new TestFunction<String>() {
            public boolean test(String s) {
                return s.length() >= 3;
            }
        });
        System.out.println("Строки >= 3 символов: " + longStrings);

        // 2. только отрицательные
        List<Integer> nums = Arrays.asList(1, -3, 7);
        List<Integer> neg = CollectionHelper.filter(nums, new TestFunction<Integer>() {
            public boolean test(Integer n) {
                return n < 0;
            }
        });
        System.out.println("Отрицательные: " + neg);

        // 3. массивы без положительных элементов
        List<int[]> arrays = Arrays.asList(
                new int[]{-1, -5, 0},
                new int[]{1, 2, 3},
                new int[]{-2, -8, -1}
        );
        List<int[]> noPos = CollectionHelper.filter(arrays, new TestFunction<int[]>() {
            public boolean test(int[] arr) {
                for (int v : arr) {
                    if (v > 0) return false;
                }
                return true;
            }
        });
        System.out.print("Массивы без положительных: ");
        for (int[] a : noPos) {
            System.out.print(Arrays.toString(a) + " ");
        }
        System.out.println();
    }

    //  3.3 reduce 
    static void demoReduce() {
        // 1. склейка строк
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        String joined = CollectionHelper.reduce(strings, new ReduceFunction<String>() {
            public String reduce(String a, String b) {
                return a + b;
            }
        }, "");
        System.out.println("Склеенная строка: " + joined);

        // 2. сумма чисел
        List<Integer> nums = Arrays.asList(1, -3, 7);
        Integer sum = CollectionHelper.reduce(nums, new ReduceFunction<Integer>() {
            public Integer reduce(Integer a, Integer b) {
                return a + b;
            }
        }, 0);
        System.out.println("Сумма: " + sum);

        // 3. общее количество элементов во вложенных списках
        List<List<Integer>> nested = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4, 5),
                Arrays.asList(6)
        );
        // сначала map → размеры, потом reduce → сумма
        List<Integer> sizes = CollectionHelper.map(nested, new ApplyFunction<List<Integer>, Integer>() {
            public Integer apply(List<Integer> list) {
                return list.size();
            }
        });
        Integer total = CollectionHelper.reduce(sizes, new ReduceFunction<Integer>() {
            public Integer reduce(Integer a, Integer b) {
                return a + b;
            }
        }, 0);
        System.out.println("Всего элементов во вложенных списках: " + total);

        // проверка пустого списка
        Integer emptySum = CollectionHelper.reduce(new ArrayList<Integer>(), new ReduceFunction<Integer>() {
            public Integer reduce(Integer a, Integer b) {
                return a + b;
            }
        }, 0);
        System.out.println("Сумма пустого списка: " + emptySum);
    }

    //  3.4 collect 
    static void demoCollect() {
        // 1. разбить на положительные и отрицательные
        List<Integer> nums = Arrays.asList(1, -3, 7);
        List<List<Integer>> posNeg = CollectionHelper.collect(nums,
                new SupplierFunction<List<List<Integer>>>() {
                    public List<List<Integer>> get() {
                        List<List<Integer>> res = new ArrayList<>();
                        res.add(new ArrayList<Integer>()); // положительные
                        res.add(new ArrayList<Integer>()); // отрицательные
                        return res;
                    }
                },
                new BiConsumerFunction<List<List<Integer>>, Integer>() {
                    public void accept(List<List<Integer>> col, Integer n) {
                        if (n >= 0) {
                            col.get(0).add(n);
                        } else {
                            col.get(1).add(n);
                        }
                    }
                }
        );
        System.out.println("Положительные: " + posNeg.get(0) + ", отрицательные: " + posNeg.get(1));

        // 2. группы по длине строк
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx", "qw");
        // используем Map: длина → список строк
        Map<Integer, List<String>> byLen = CollectionHelper.collect(strings,
                new SupplierFunction<Map<Integer, List<String>>>() {
                    public Map<Integer, List<String>> get() {
                        return new HashMap<>();
                    }
                },
                new BiConsumerFunction<Map<Integer, List<String>>, String>() {
                    public void accept(Map<Integer, List<String>> map, String s) {
                        int len = s.length();
                        if (!map.containsKey(len)) {
                            map.put(len, new ArrayList<String>());
                        }
                        map.get(len).add(s);
                    }
                }
        );
        System.out.println("Группы по длине: " + byLen);

        // 3. набор без дубликатов (Set)
        List<String> withDups = Arrays.asList("qwerty", "asdfg", "qwerty", "qw");
        Set<String> unique = CollectionHelper.collect(withDups,
                new SupplierFunction<Set<String>>() {
                    public Set<String> get() {
                        return new HashSet<>();
                    }
                },
                new BiConsumerFunction<Set<String>, String>() {
                    public void accept(Set<String> set, String s) {
                        set.add(s);
                    }
                }
        );
        System.out.println("Уникальные: " + unique);
    }
}
