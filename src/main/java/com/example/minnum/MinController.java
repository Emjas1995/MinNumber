package com.example.minnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.PriorityQueue;

@RestController
@RequestMapping("/api")
public class MinController {
    @Operation(summary = "Find Nth minimal number from Excel file")
    @PostMapping("/find-nth-min")
    public int findNthMinimal(
            @Parameter(description = "Excel file with numbers in a column") 
            @RequestParam("file") MultipartFile file,
            @Parameter(description = "N-th minimal number to find (1-based)") 
            @RequestParam("n") int n) throws IOException {
        
        int[] numbers = ExcelReader.readNumbersFromExcel(file);
        return findNthMinimal(numbers, n);
    }

    //  алгоритм поиска 
    private int findNthMinimal(int[] numbers, int n) {
        if (n <= 0 || n > numbers.length) {
            throw new IllegalArgumentException("N must be between 1 and array length");
        }

        
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(n, (a, b) -> b - a);

        for (int num : numbers) {
            if (maxHeap.size() < n) {
                maxHeap.offer(num);
            } else if (num < maxHeap.peek()) {
                maxHeap.poll();
                maxHeap.offer(num);
            }
        }

        return maxHeap.peek();
    }
}
    

