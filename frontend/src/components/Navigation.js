import React from 'react';
import { Link as RouterLink } from 'react-router-dom';
import {
  AppBar,
  Toolbar,
  Button,
  Box,
  Typography,
  Container,
} from '@mui/material';
import { Add, List, Home } from '@mui/icons-material';

const Navigation = () => {
  return (
    <Box sx={{ mb: 3 }}>
      <Container>
        <Box sx={{ display: 'flex', gap: 2, flexWrap: 'wrap' }}>
          <Button
            component={RouterLink}
            to="/"
            variant="contained"
            startIcon={<Home />}
            sx={{ minWidth: 120 }}
          >
            Home
          </Button>
          
          <Button
            component={RouterLink}
            to="/customers"
            variant="outlined"
            startIcon={<List />}
            sx={{ minWidth: 120 }}
          >
            Customers
          </Button>
          
          <Button
            component={RouterLink}
            to="/customers/add"
            variant="outlined"
            startIcon={<Add />}
            sx={{ minWidth: 120 }}
          >
            Add Customer
          </Button>
        </Box>
      </Container>
    </Box>
  );
};

export default Navigation; 