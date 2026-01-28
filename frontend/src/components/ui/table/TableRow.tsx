import { Column } from "./table.types";

interface TableRowProps<T> {
  row: T;
  columns: Column<T>[];
}

const TableRow = <T,>({ row, columns }: TableRowProps<T>) => {
  return (
    <tr className="hover:bg-gray-50 transition">
      {columns.map((col) => (
        <td
          key={String(col.accessor)}
          className="border px-3 py-2 text-sm"
        >
          {String(row[col.accessor])}
        </td>
      ))}
    </tr>
  );
};

export default TableRow;
