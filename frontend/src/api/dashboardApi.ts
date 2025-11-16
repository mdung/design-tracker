import api from './axios'

export interface DashboardStats {
  totalProjects: number
  totalTasks: number
  completedTasks: number
  inProgressTasks: number
}

export const dashboardApi = {
  getStats: async (): Promise<DashboardStats> => {
    const response = await api.get<DashboardStats>('/dashboard/stats')
    return response.data
  },
}

