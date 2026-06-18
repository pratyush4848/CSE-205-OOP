package Q15;

import java.io.*;
import java.util.*;

abstract class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }

    abstract double calculatePay();
}
