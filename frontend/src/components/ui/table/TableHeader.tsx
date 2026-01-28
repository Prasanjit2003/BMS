import { Column } from "./table.types";

interface TableHeaderProps<T> {
  columns: Column<T>[];
}

const TableHeader = <T,>({ columns }: TableHeaderProps<T>) => {
  return (
    <thead>
      <tr>
        {columns.map((col) => (
          <th
            key={String(col.accessor)}
            className="border px-3 py-2 text-left text-sm font-semibold bg-gray-50"
          >
            {col.header}
          </th>
        ))}
      </tr>
    </thead>
  );
};

export default TableHeader;
