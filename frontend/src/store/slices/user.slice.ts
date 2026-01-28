import { createSlice, PayloadAction } from "@reduxjs/toolkit";

interface UserState {
  userId: string | null;
  email: string | null;
  status: "ACTIVE" | "INACTIVE" | "BLOCKED" | null;
}

const initialState: UserState = {
  userId: null,
  email: null,
  status: null,
};

const userSlice = createSlice({
  name: "user",
  initialState,
  reducers: {
    setUser: (
      state,
      action: PayloadAction<{
        userId: string;
        email: string;
        status: "ACTIVE" | "INACTIVE" | "BLOCKED";
      }>
    ) => {
      state.userId = action.payload.userId;
      state.email = action.payload.email;
      state.status = action.payload.status;
    },

    clearUser: (state) => {
      state.userId = null;
      state.email = null;
      state.status = null;
    },
  },
});

export const { setUser, clearUser } = userSlice.actions;
export default userSlice.reducer;
