import java.util.Scanner;

public class PageTableMap {
    private final static int LOGBASE = 2;
    private static Scanner _scanner = new Scanner(System.in);
    private static int _page = -1;
    private static int _pte = -1;
    private static int _physicalMemSize = -1;
    private static int _virtualMemSize = -1;
    private static long _virtualAddr = -1;
    private static long _physicalAddr = -1;

    public static void start() {
        setPageSize();
        setPteSize();
        setVirtualMemorySize();
        setPhysicalMemorySize();

        if (getMemoryAsKB(_physicalMemSize) < getMemoryAsKB(_virtualMemSize)) {
            System.out.println("Error: Physical memory is smaller than virtual memory!");
            return;
        }

        setVirtualAddress();
        setPhysicalAddress();

        printMemoryInfo();
        printVirtualAddressInfo();

        System.out.println("\nPhysical Address (base_10 decimal): " + getPhysicalAddress());
        _scanner.close();
    }


    private static void setPageSize() {
        System.out.print("Enter page size in bytes: ");
        _page = readPositiveInt();
    }

    private static void setPteSize() {
        System.out.print("Enter size of a PTE (Page Table Entry) in bytes: ");
        _pte = readPositiveInt();
    }

    private static void setPhysicalMemorySize() {
        System.out.print("Enter size of physical memory in KB: ");
        _physicalMemSize = readPositiveInt();
    }

    private static void setVirtualMemorySize() {
        System.out.print("Enter size of virtual memory in KB: ");
        _virtualMemSize = readPositiveInt();
    }

    private static void setVirtualAddress() {
        System.out.print("Enter virtual address (base_10 decimal): ");
        _virtualAddr = readAddressOf(_virtualMemSize);
    }

    private static void setPhysicalAddress() {
        System.out.print("Enter physical frame start address (base_10 decimal): ");
        _physicalAddr = readAddressOf(_physicalMemSize);
    }

    private static long getMemoryAsKB(int memory){
        return memory  * (long) 1024;
    }

    private static long getNumberOfPages() {
        return getMemoryAsKB(_virtualMemSize) / _page;
    }

    private static long getPhysicalAddress(){
        return _physicalAddr + extractOffset();
    }

    private static int getOffsetBits() {
        return (int) (Math.log(_page) / Math.log(LOGBASE));
    }

    private static int getVirtualAddressBits() {
        return (int) (Math.log(getMemoryAsKB(_virtualMemSize)) / Math.log(LOGBASE));
    }

    private static long extractVPN() {
        return _virtualAddr >> getOffsetBits();
    }

    private static long extractOffset() {
        return _virtualAddr & (((long) 1 << getOffsetBits()) - 1);
    }

    private static String toBinaryString() {
        String binary = Long.toBinaryString(_virtualAddr);
        return String.format("%" + getVirtualAddressBits() + "s", binary).replace(' ', '0');
    }

    private static void printMemoryInfo() {
        System.out.println("\nMemory Info:");
        System.out.println("Number of pages: " + getNumberOfPages());
        System.out.println("Size of page table in bytes: " + getNumberOfPages() * _pte);
        System.out.println("Number of bits in offset: " + getOffsetBits());
        System.out.println("Number of bits in VPN: " + (getVirtualAddressBits() - getOffsetBits()));
    }

    private static void printVirtualAddressInfo() {
        System.out.println("\nVirtual Address Info:");
        System.out.println("Binary equivalent: " + toBinaryString());
        System.out.println("VPN (base_10 decimal): " + extractVPN());
        System.out.println("Offset (base_10 decimal): " + extractOffset());
    }

    private static long readAddressOf(int whichMemory) {
        long memoryBytes = (whichMemory * (long) 1024);
        while (true) {
            String input = _scanner.nextLine();
            try {
                long addr = Long.parseLong(input);
                if (addr > 0 || addr < memoryBytes) {
                    return addr;
                }
                System.out.println("Must be between 0 and " + (memoryBytes - 1));
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a base_10 decimal number.");
            }
        }
    }

    private static int readPositiveInt() {
        while (true) {
            String input = _scanner.nextLine();
            try {
                int val = Integer.parseInt(input);
                if (val > 0) {
                    return val;
                }
                System.out.println("Must be a positive integer.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
            }
        }
    }
}
