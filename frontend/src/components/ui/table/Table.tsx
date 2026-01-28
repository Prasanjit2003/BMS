import { Column } from "./table.types";
import TableHeader from "./TableHeader";
import TableRow from "./TableRow";

interface TableProps<T> {
  columns: Column<T>[];
  data: T[];
}

const Table = <T,>({ columns, data }: TableProps<T>) => {
  return (
    <table className="w-full border border-gray-200 rounded">
      <TableHeader columns={columns} />
      <tbody>
        {data.map((row, index) => (
          <TableRow
            key={index}
            row={row}
            columns={columns}
          />
        ))}
      </tbody>
    </table>
  );
};

export default Table;
