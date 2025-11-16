import { useParams, useNavigate } from 'react-router-dom'
import { useQuery } from '@tanstack/react-query'
import {
  Container,
  Typography,
  Box,
  AppBar,
  Toolbar,
  Button,
  Paper,
  CircularProgress,
} from '@mui/material'
import { useAuth } from '../../context/AuthContext'
import { projectApi } from '../../api/projectApi'

const ProjectDetail = () => {
  const { id } = useParams<{ id: string }>()
  const navigate = useNavigate()
  const { logout } = useAuth()

  const { data: project, isLoading } = useQuery({
    queryKey: ['project', id],
    queryFn: () => projectApi.getById(Number(id)),
    enabled: !!id,
  })

  if (isLoading) {
    return (
      <Box display="flex" justifyContent="center" alignItems="center" minHeight="100vh">
        <CircularProgress />
      </Box>
    )
  }

  if (!project) {
    return <Typography>Project not found</Typography>
  }

  return (
    <Box>
      <AppBar position="static">
        <Toolbar>
          <Typography variant="h6" component="div" sx={{ flexGrow: 1 }}>
            Design Tracker
          </Typography>
          <Button color="inherit" onClick={() => navigate('/')}>
            Dashboard
          </Button>
          <Button color="inherit" onClick={() => navigate('/projects')}>
            Projects
          </Button>
          <Button color="inherit" onClick={logout}>
            Logout
          </Button>
        </Toolbar>
      </AppBar>

      <Container maxWidth="lg" sx={{ mt: 4, mb: 4 }}>
        <Button onClick={() => navigate('/projects')} sx={{ mb: 2 }}>
          ← Back to Projects
        </Button>

        <Paper sx={{ p: 3 }}>
          <Typography variant="h4" gutterBottom>
            {project.name}
          </Typography>
          <Typography variant="body1" paragraph>
            {project.description || 'No description'}
          </Typography>
          <Box sx={{ mt: 2 }}>
            <Typography variant="body2">
              <strong>Status:</strong> {project.status}
            </Typography>
            <Typography variant="body2">
              <strong>Priority:</strong> {project.priority}
            </Typography>
            {project.managerName && (
              <Typography variant="body2">
                <strong>Manager:</strong> {project.managerName}
              </Typography>
            )}
            {project.clientName && (
              <Typography variant="body2">
                <strong>Client:</strong> {project.clientName}
              </Typography>
            )}
          </Box>
        </Paper>
      </Container>
    </Box>
  )
}

export default ProjectDetail

