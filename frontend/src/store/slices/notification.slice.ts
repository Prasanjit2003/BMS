import { createSlice, PayloadAction } from "@reduxjs/toolkit";

interface Notification {
  id: string;
  type: "SUCCESS" | "ERROR" | "INFO";
  message: string;
}

interface NotificationState {
  notifications: Notification[];
}

const initialState: NotificationState = {
  notifications: [],
};

const notificationSlice = createSlice({
  name: "notification",
  initialState,
  reducers: {
    addNotification: (
      state,
      action: PayloadAction<Notification>
    ) => {
      state.notifications.push(action.payload);
    },

    removeNotification: (
      state,
      action: PayloadAction<string>
    ) => {
      state.notifications = state.notifications.filter(
        (n) => n.id !== action.payload
      );
    },
  },
});

export const {
  addNotification,
  removeNotification,
} = notificationSlice.actions;

export default notificationSlice.reducer;
